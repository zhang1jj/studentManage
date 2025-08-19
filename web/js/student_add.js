/**
 * 
 */

	 //  写添加学生信息的函数
	 
	 //事件纯dom写法
	 /*  document.addEventListener("DOMContentLoaded", function () {
	     const form = document.getElementById("addStudentForm");

	     form.addEventListener("submit", function (e) {
	         e.preventDefault();*/
	// jquery 事件写法更简洁  
	$(document).ready(function () { //这个是必须所有元素加载完之后再去响应  否则会导致元素缺失
	    $('#addStudentForm').on('submit', function (e) {
	        e.preventDefault(); // 阻止表单提交默认刷新页面

	         const student = {
	             name: document.getElementById("name").value,
	             gender: document.getElementById("gender").value,
	             className: document.getElementById("className").value,
	             credit: parseFloat(document.getElementById("credit").value)
	         };

			 //  fetch+promise写法
	         fetch("AddStudentServlet", {
	             method: "POST",
	             headers: {
	                 "Content-Type": "application/json"
	             },
	             body: JSON.stringify(student)
	         })
	         .then(res => res.text())//这是读取res对象 包含ok status   res.text()：将响应体当作文本获取 此外还有res.json
	         .then(msg => {  //是你从 res 中读取到的真正的数据（文本或对象）
	             alert(msg);
	             //form.reset();  dom写法的清空
				 $('#addStudentForm')[0].reset(); // 清空表单
	           
	         })
	         .catch(err => {
	             alert("添加失败：" + err);
	         });
	     });
	 });

	 
			//  写法一  jqueary ajax写法   ajax请求
		   /* $.ajax({
		      url: 'AddStudentServlet',
		      type: 'POST',
		      contentType: 'application/json',//数据交互的格式json
		      data: JSON.stringify(student),
		      success: function(response) {
		        alert(response);  // 显示后端返回信息
		        $('#addStudentForm')[0].reset();  // 清空表单
		        
		      },
		      error: function() {
		        alert('添加失败');
		      }
		    });*/
	     
		
			
			
			
	
		

