/**
 * 
 */

	$(document).ready(function () {
		loadStudentList ();
	});

	
	function loadStudentList () {
           $.ajax({
               url: "StudentListServlet",
               method: "GET",
               dataType: "json",
               success: function (data) {
                   let tbody = $("#studentTableBody");
                   tbody.empty(); // 清空表格
                   $.each(data, function (i, student) {
                       let row = `<tr data-id="${student.id}"> <!-- data-id每一行数据的标志-->
                           <td>${student.id}</td>
                           <td>${student.name}</td>
                           <td>${student.className}</td>
                           <td>${student.gender}</td>
                           <td>${student.credit}</td>
						   <td>
						   		<button class="editBtn">编辑</button>
						   		<button class="deleteBtn">删除</button>
						   </td>
                       </tr>`;
                       tbody.append(row);
                   });
               },
               error: function () {
                   alert("获取学生数据失败，请检查登录状态或网络");
               }
           });
       };
        
	   // 点击删除
	   $(document).on("click", ".deleteBtn", function () {
	       const id = $(this).closest("tr").data("id");
	       if (confirm("确定要删除该学生吗？")) {
	          /* ajax的写法
			   $.ajax({
	               url: "DeleteStudentServlet?id=" + id,
	               method: "GET",
	               success: function (res) {
	                   alert("删除成功");
	                   loadStudentList(); // 重新加载
	               },
	               error: function () {
	                   alert("删除失败");
	               }
	           });*/
			   /*
			   	fetch 写法
			   */
			  fetch("DeleteStudentServlet?id="+id)
			  .then(res=>res.text())
			  .then(msg=>{
				alert(msg);
				loadStudentList ()
			  })
			  .catch(err => {
			    alert("编辑失败：" + err);
			   });
	       }
	   });

	   // 点击编辑
	   $(document).on("click", ".editBtn", function () {
	       const row = $(this).closest("tr");
		   const id = row.data("id");
		   const name = row.find("td:eq(1)").text();
		   const className = row.find("td:eq(2)").text();
		   const gender = row.find("td:eq(3)").text();
		   const credit = row.find("td:eq(4)").text();

		   // 填充到弹窗表单中
		   $('#editId').val(id);
		   $('#editName').val(name);
		   $('#editClassName').val(className);
		   $('#editGender').val(gender);
		   $('#editCredit').val(credit);

		   // 显示弹窗
		   $('#editModal').show();
	   });
	   
	   
	   //点击编辑保存按钮
	   $(document).on('submit',function (){
			
		  const student = {
					 id:$('#editId').val(),
		             name: $("#editName").val(),
		             gender: $("#editGender").val(),
		             className: $("#editClassName").val(),
		             credit:$("#editCredit").val()
		         };
			fetch("UpdateStudentServlet",{
				method:'post',
				headers:{
					'Content-Type':"application/json"
				},
				body:JSON.stringify(student)
			})
			.then(res => res.text())//这是读取res对象 包含ok status   res.text()：将响应体当作文本获取 此外还有res.json
			.then(msg => {  //是你从 res 中读取到的真正的数据（文本或对象）
			      alert(msg);
				  loadStudentList ()     
			         })
			 .catch(err => {
			             alert("编辑失败：" + err);
			  });
	   })
	   
	   
	   
	   
	   