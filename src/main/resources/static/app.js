const API_URL = 'http://localhost:8080/api/jobs';

// 格式化日期时间 - 移到前面
function formatDateTime(dateTimeStr) {
    if (!dateTimeStr) return '';
    const date = new Date(dateTimeStr);
    return date.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
    });
}

// 页面加载时获取所有岗位
document.addEventListener('DOMContentLoaded', function() {
    loadAllJobs();

    // 添加岗位表单提交
    document.getElementById('addJobForm').addEventListener('submit', function(e) {
        e.preventDefault();
        addJob();
    });

    // 编辑岗位表单提交
    document.getElementById('editJobForm').addEventListener('submit', function(e) {
        e.preventDefault();
        updateJob();
    });
});

// 加载所有岗位
function loadAllJobs() {
    fetch(API_URL)
        .then(response => response.json())
        .then(data => {
            displayJobs(data);
        })
        .catch(error => {
            console.error('Error:', error);
            alert('加载岗位列表失败！');
        });
}

// 搜索岗位
function searchJobs() {
    const companyName = document.getElementById('searchCompany').value;
    const positionName = document.getElementById('searchPosition').value;

    let url = API_URL + '/search?';
    if (companyName) url += `companyName=${encodeURIComponent(companyName)}&`;
    if (positionName) url += `positionName=${encodeURIComponent(positionName)}`;

    fetch(url)
        .then(response => response.json())
        .then(data => {
            displayJobs(data);
        })
        .catch(error => {
            console.error('Error:', error);
            alert('搜索失败！');
        });
}

// 显示岗位列表
function displayJobs(jobs) {
    const jobList = document.getElementById('jobList');

    if (jobs.length === 0) {
        jobList.innerHTML = '<div class="empty-message">暂无岗位记录</div>';
        return;
    }

    jobList.innerHTML = jobs.map(job => `
        <div class="job-card">
            <div class="job-header">
                <div class="job-title">${job.positionName}</div>
                <div class="job-salary">${job.salary || '面议'}</div>
            </div>
            <div class="job-company">📍 ${job.companyName}</div>
            <div class="job-requirements">${job.requirements || '暂无要求说明'}</div>
            <div class="job-time">创建时间：${formatDateTime(job.createTime)}</div>
            <div class="job-actions">
                <button class="btn btn-edit" onclick="openEditModal(${job.id})">编辑</button>
                <button class="btn btn-danger" onclick="deleteJob(${job.id})">删除</button>
            </div>
        </div>
    `).join('');
}

// 添加岗位
function addJob() {
    const jobData = {
        companyName: document.getElementById('companyName').value,
        positionName: document.getElementById('positionName').value,
        salary: document.getElementById('salary').value,
        requirements: document.getElementById('requirements').value
    };

    fetch(API_URL, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(jobData)
    })
        .then(response => response.json())
        .then(data => {
            alert('岗位添加成功！');
            document.getElementById('addJobForm').reset();
            loadAllJobs();
        })
        .catch(error => {
            console.error('Error:', error);
            alert('添加失败！');
        });
}

// 打开编辑模态框
function openEditModal(jobId) {
    fetch(`${API_URL}/${jobId}`)
        .then(response => response.json())
        .then(job => {
            document.getElementById('editJobId').value = job.id;
            document.getElementById('editCompanyName').value = job.companyName;
            document.getElementById('editPositionName').value = job.positionName;
            document.getElementById('editSalary').value = job.salary || '';
            document.getElementById('editRequirements').value = job.requirements || '';

            document.getElementById('editModal').style.display = 'block';
        })
        .catch(error => {
            console.error('Error:', error);
            alert('获取岗位信息失败！');
        });
}

// 关闭编辑模态框
function closeEditModal() {
    document.getElementById('editModal').style.display = 'none';
}

// 更新岗位
function updateJob() {
    const jobId = document.getElementById('editJobId').value;
    const jobData = {
        companyName: document.getElementById('editCompanyName').value,
        positionName: document.getElementById('editPositionName').value,
        salary: document.getElementById('editSalary').value,
        requirements: document.getElementById('editRequirements').value
    };

    fetch(`${API_URL}/${jobId}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(jobData)
    })
        .then(response => response.json())
        .then(data => {
            alert('岗位信息更新成功！');
            closeEditModal();
            loadAllJobs();
        })
        .catch(error => {
            console.error('Error:', error);
            alert('更新失败！');
        });
}

// 删除岗位
function deleteJob(jobId) {
    if (!confirm('确定要删除这个岗位吗？')) {
        return;
    }

    fetch(`${API_URL}/${jobId}`, {
        method: 'DELETE'
    })
        .then(response => {
            if (response.ok) {
                alert('岗位删除成功！');
                loadAllJobs();
            } else {
                alert('删除失败！');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('删除失败！');
        });
}

// 点击模态框外部关闭
window.onclick = function(event) {
    const modal = document.getElementById('editModal');
    if (event.target == modal) {
        closeEditModal();
    }
}