async function uploadImage(input, fieldId, previewId) {
    var file = input.files && input.files[0];
    if (!file) {
        return;
    }
    setUploadBusy(input, true);
    try {
        var url = await uploadPetFile(file);
        var field = document.getElementById(fieldId);
        if (field) {
            field.value = url;
        }
        var preview = document.getElementById(previewId);
        if (preview) {
            preview.src = window.APP_CTX + url;
            preview.style.display = 'block';
        }
    } catch (e) {
        alert(e.message || '图片上传失败，请稍后重试');
    } finally {
        input.value = '';
        setUploadBusy(input, false);
    }
}

async function uploadGalleryImages(input, fieldId, previewId) {
    var field = document.getElementById(fieldId);
    var preview = document.getElementById(previewId);
    if (!field || !preview) return;
    var paths = field.value ? field.value.split(',').filter(Boolean) : [];
    setUploadBusy(input, true);
    try {
        for (var i = 0; i < input.files.length; i++) {
            try {
                var url = await uploadPetFile(input.files[i]);
                paths.push(url);
                field.value = paths.join(',');
                var image = document.createElement('img');
                image.src = window.APP_CTX + url;
                image.alt = '更多照片';
                image.className = 'rounded';
                image.style.cssText = 'width:100px;height:80px;object-fit:cover';
                preview.appendChild(image);
            } catch (e) {
                alert(input.files[i].name + '：' + (e.message || '上传失败'));
            }
        }
    } finally {
        input.value = '';
        setUploadBusy(input, false);
    }
}

function setUploadBusy(input, busy) {
    if (!input.form) return;
    var count = Number(input.form.getAttribute('data-upload-count') || '0');
    count = Math.max(0, count + (busy ? 1 : -1));
    input.form.setAttribute('data-upload-count', String(count));
    input.form.setAttribute('aria-busy', String(count > 0));
    var submit = input.form.querySelector('button[type="submit"]');
    if (submit) submit.disabled = count > 0;
}

async function uploadPetFile(file) {
    if (file.size > 5 * 1024 * 1024) throw new Error('图片不能超过 5 MB');
    var formData = new FormData();
    formData.append('file', file);
    var response = await fetch(window.APP_CTX + (window.UPLOAD_ENDPOINT || '/admin/upload'), { method: 'POST', body: formData });
    if (!response.ok) throw new Error(response.status === 403 ? '请重新登录管理员账号' : '上传服务暂时不可用');
    var data = await response.json();
    if (!data || data.code !== 0) throw new Error((data && data.msg) || '图片上传失败');
    return data.url;
}
