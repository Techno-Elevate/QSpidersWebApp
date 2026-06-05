package com.qspiders.webapp.web;

final class LayoutHelper {

    private LayoutHelper() {}

    static String escapeHtml(String value) {
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    static String page(String title, String activeNav, String bodyHtml) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
              <meta charset="UTF-8"/>
              <meta name="viewport" content="width=device-width, initial-scale=1"/>
              <title>%s · QSpiders</title>
              <link rel="stylesheet" href="/css/style.css"/>
            </head>
            <body>
              %s
              <div class="page-wrap">
                %s
              </div>
              <footer class="site-footer">
                <p>QSpiders Web App · Spring Boot demo · Built with Java &amp; Maven</p>
              </footer>
            </body>
            </html>
            """.formatted(escapeHtml(title), nav(activeNav), bodyHtml);
    }

    private static String nav(String active) {
        String home = link("/", "Home", "home".equals(active));
        String hello = link("/hello?name=Guest", "Hello URL", "hello".equals(active));
        String stat = link("/static-content.html", "Static Page", "static".equals(active));
        String greet = link("/greet", "Greet Form", "greet".equals(active));
        return """
            <header class="site-header">
              <div class="nav-inner">
                <a class="brand" href="/">
                  <span class="brand-mark">Q</span>
                  <span class="brand-text">QSpiders<span class="brand-sub">Web</span></span>
                </a>
                <nav class="nav-links" aria-label="Main">
                  %s %s %s %s
                </nav>
              </div>
            </header>
            """.formatted(home, hello, stat, greet);
    }

    private static String link(String href, String label, boolean active) {
        String cls = active ? "nav-link active" : "nav-link";
        return "<a class=\"" + cls + "\" href=\"" + href + "\">" + escapeHtml(label) + "</a>";
    }
}
