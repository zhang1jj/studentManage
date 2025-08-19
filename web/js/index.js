/**
 * 
 */


  // 页面加载完成后获取登录用户名
  window.onload = function() {
    fetch("GetUserServlet")
      .then(res => res.json())
      .then(data => {
        document.getElementById("welcome").innerHTML =
          "欢迎你，" + data.username + "！<a class='logout' href='javascript:void(0)' onclick='logout()'>退出</a>";
      })
      .catch(err => {
        console.error("获取用户名失败", err);
      });
  };

  function logout() {
    fetch("LogoutServlet", { method: "POST" }).then(() => {
      window.location.href = "login.html";
    });
  }




  function toggleMenu(id) {
	    const menu = document.getElementById(id);
	    menu.style.display = menu.style.display === "block" ? "none" : "block";
	  }

  function loadPage(url) {
    /*  fetch的写法
	fetch(url)
      .then(res => {
        if (!res.ok) throw new Error("加载失败");
        return res.text();
      })
      .then(html => {
        document.getElementById("contentArea").innerHTML = html;
		// 动态加载 JS
		const script1 = document.createElement("script");
		script1.src = "static/jquery-3.7.1.js";
		document.body.appendChild(script1);
		
		const script2 = document.createElement("script");
		script2.src = "js/student_list.js";
		document.body.appendChild(script2);
      })
      .catch(err => {
        document.getElementById("contentArea").innerHTML = `<p style="color:red;">页面加载失败：${err.message}</p>`;
      });*/
	  
	  /*ifram的写法*/
	  document.getElementById("pageFrame").src=url;
  }

  function logout() {
    fetch("LogoutServlet", {
      method: "POST"
    }).then(() => {
      window.location.href = "login.html";
    });
  }