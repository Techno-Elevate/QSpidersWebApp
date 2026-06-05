package com.qspiders.webapp.web;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @GetMapping(value = "/hello", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String helloByParam(@RequestParam(name = "name", defaultValue = "World") String name) {
        String safe = LayoutHelper.escapeHtml(name);
        String initial = safe.isEmpty() ? "?" : safe.substring(0, 1).toUpperCase();
        String body = """
            <section class="hero-panel result-panel">
              <div class="avatar" aria-hidden="true">%s</div>
              <p class="eyebrow">URL parameter demo</p>
              <h1 class="hero-title">Hello, <span class="accent">%s</span>!</h1>
              <p class="lead">This greeting was generated from <code>?name=%s</code> in the request URL.</p>
              <div class="pill-row">
                <span class="pill">GET /hello</span>
                <span class="pill pill-soft">@RequestParam</span>
              </div>
              <div class="action-row">
                <a class="btn btn-primary" href="/hello?name=%s">Try another name</a>
                <a class="btn btn-ghost" href="/greet">Use the form instead</a>
              </div>
            </section>
            """.formatted(initial, safe, safe, safe);
        return LayoutHelper.page("Hello " + name, "hello", body);
    }

    @GetMapping(value = "/greet", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String greetForm() {
        String body = """
            <section class="hero-panel">
              <p class="eyebrow">Interactive demo</p>
              <h1 class="hero-title">Who should we greet?</h1>
              <p class="lead">Type your name below and submit — the server will respond with a personalized hello message.</p>
            </section>
            <section class="card form-card">
              <form class="greet-form" method="post" action="/greet">
                <label class="field-label" for="name">Your name</label>
                <div class="input-group">
                  <span class="input-icon" aria-hidden="true">👤</span>
                  <input id="name" name="name" type="text" required minlength="1" maxlength="80"
                         placeholder="e.g. Priya, Alex, Sam…" autocomplete="name"/>
                </div>
                <p class="field-hint">POST request · form field <code>name</code></p>
                <button class="btn btn-primary btn-block" type="submit">Say Hello →</button>
              </form>
            </section>
            <section class="info-grid">
              <article class="info-card">
                <h3>Step 1</h3>
                <p>Browser sends a <strong>POST</strong> to <code>/greet</code> with your name.</p>
              </article>
              <article class="info-card">
                <h3>Step 2</h3>
                <p>Spring maps the field to <code>@RequestParam String name</code>.</p>
              </article>
              <article class="info-card">
                <h3>Step 3</h3>
                <p>Controller returns HTML: <strong>Hello &lt;name&gt;</strong>.</p>
              </article>
            </section>
            """;
        return LayoutHelper.page("Greet", "greet", body);
    }

    @PostMapping(value = "/greet", produces = MediaType.TEXT_HTML_VALUE)
    @ResponseBody
    public String greetSubmit(@RequestParam String name) {
        String trimmed = name.trim();
        String safe = LayoutHelper.escapeHtml(trimmed);
        String initial = safe.isEmpty() ? "?" : safe.substring(0, 1).toUpperCase();
        String body = """
            <section class="hero-panel result-panel success-panel">
              <div class="avatar avatar-success" aria-hidden="true">%s</div>
              <p class="eyebrow">Form submitted</p>
              <h1 class="hero-title">Hello, <span class="accent">%s</span>!</h1>
              <p class="lead">Thanks for submitting the form. Your name was received server-side and echoed back safely.</p>
              <div class="pill-row">
                <span class="pill pill-success">POST /greet</span>
                <span class="pill pill-soft">200 OK</span>
              </div>
              <div class="action-row">
                <a class="btn btn-primary" href="/greet">Greet someone else</a>
                <a class="btn btn-ghost" href="/hello?name=%s">Try URL param</a>
              </div>
            </section>
            """.formatted(initial, safe, safe);
        return LayoutHelper.page("Hello " + trimmed, "greet", body);
    }
}
