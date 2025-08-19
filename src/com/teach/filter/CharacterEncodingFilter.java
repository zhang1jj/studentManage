package com.teach.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebFilter("/*") // 对所有请求生效
public class CharacterEncodingFilter implements Filter {
	

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
    	//获取请求路径
    	 HttpServletRequest req = (HttpServletRequest) request;
	     HttpServletResponse resp = (HttpServletResponse) response;
	        //获取请求路径
	     String uri = req.getRequestURI();
//       针对非js、css、webp等设置请求与响应添加字符编码
    	if(!uri.endsWith(".js") &&! uri.endsWith(".css") &&! uri.endsWith(".webp") ) {
    		request.setCharacterEncoding("UTF-8");          // 请求编码
            response.setContentType("text/html;charset=UTF-8"); // 响应编码
    	}
          
     // 放行
        chain.doFilter(request, response); 
    }

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {
		
		// TODO Auto-generated method stub
		System.out.println("编码过滤器初始化");
	}
}