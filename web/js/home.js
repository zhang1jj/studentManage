/**
 * 
 */


function addStudent(event) {
    event.preventDefault(); // 阻止默认提交刷新页面
    
    const student = {
      name: document.getElementById('name').value,
      gender: document.getElementById('gender').value,
      className: parseInt(document.getElementById('className').value),
      credit: document.getElementById('credit').value
    };

    fetch('AddStudentServlet', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(student)
    })
    .then(res => res.text())
    .then(msg => {
      alert(msg);
      loadStudents();  // 重新加载学生列表
      document.getElementById('addStudentForm').reset();
    })
    .catch(err => alert('添加失败:' + err));
  }


function loadStudents() {
      fetch("StudentListServlet")
        .then(res => res.json())
        .then(data => {
          const table = document.getElementById("studentTable");
          table.innerHTML = "";
          data.forEach(s => {
            table.innerHTML += `
              <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.gender}</td>
                <td>${s.age}</td>
                <td>${s.major}</td>
                <td>
                  <button onclick="editStudent(${s.id})">编辑</button>
                  <button onclick="deleteStudent(${s.id})">删除</button>
                </td>
              </tr>
            `;
          });
        });
    }

    function deleteStudent(id) {
      if (confirm("确定删除该学生？")) {
        fetch("DeleteStudentServlet?id=" + id, { method: "GET" })
          .then(res => res.text())
          .then(msg => {
            alert(msg);
            loadStudents();
          });
      }
    }

    function editStudent(id) {
      // 可选择弹出框方式或跳转到编辑页面
      window.location.href = `editStudent.html?id=${id}`;
    }

    window.onload = loadStudents;