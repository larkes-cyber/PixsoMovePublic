package com.larkes.pixsomove.feature.admin.template

fun configEditorTemplate(currentConfig: Map<String, Any>): String {
    return """
        <!DOCTYPE html>
        <html lang="en">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Application Configuration</title>
            <style>
                * {
                    margin: 0;
                    padding: 0;
                    box-sizing: border-box;
                }

                body {
                    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, sans-serif;
                    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                    min-height: 100vh;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                    padding: 20px;
                }

                .container {
                    background: white;
                    border-radius: 16px;
                    box-shadow: 0 20px 60px rgba(0, 0, 0, 0.3);
                    max-width: 800px;
                    width: 100%;
                    padding: 40px;
                }

                h1 {
                    color: #2d3748;
                    font-size: 28px;
                    margin-bottom: 10px;
                    font-weight: 600;
                }

                .subtitle {
                    color: #718096;
                    font-size: 14px;
                    margin-bottom: 30px;
                }

                .form-group {
                    margin-bottom: 20px;
                }

                label {
                    display: block;
                    color: #4a5568;
                    font-size: 14px;
                    font-weight: 500;
                    margin-bottom: 8px;
                }

                input[type="text"],
                input[type="password"] {
                    width: 100%;
                    padding: 12px 16px;
                    border: 2px solid #e2e8f0;
                    border-radius: 8px;
                    font-size: 14px;
                    color: #2d3748;
                    transition: border-color 0.3s ease;
                }

                input[type="text"]:focus,
                input[type="password"]:focus {
                    outline: none;
                    border-color: #667eea;
                }

                .switch-container {
                    display: flex;
                    align-items: center;
                    gap: 12px;
                }

                .switch {
                    position: relative;
                    display: inline-block;
                    width: 50px;
                    height: 28px;
                }

                .switch input {
                    opacity: 0;
                    width: 0;
                    height: 0;
                }

                .slider {
                    position: absolute;
                    cursor: pointer;
                    top: 0;
                    left: 0;
                    right: 0;
                    bottom: 0;
                    background-color: #cbd5e0;
                    transition: 0.4s;
                    border-radius: 34px;
                }

                .slider:before {
                    position: absolute;
                    content: "";
                    height: 20px;
                    width: 20px;
                    left: 4px;
                    bottom: 4px;
                    background-color: white;
                    transition: 0.4s;
                    border-radius: 50%;
                }

                input:checked + .slider {
                    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                }

                input:checked + .slider:before {
                    transform: translateX(22px);
                }

                .switch-label {
                    color: #4a5568;
                    font-size: 14px;
                }

                .button-group {
                    display: flex;
                    gap: 12px;
                    margin-top: 24px;
                }

                button {
                    flex: 1;
                    padding: 14px 24px;
                    border: none;
                    border-radius: 8px;
                    font-size: 14px;
                    font-weight: 600;
                    cursor: pointer;
                    transition: all 0.3s ease;
                }

                .btn-primary {
                    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
                    color: white;
                }

                .btn-primary:hover {
                    transform: translateY(-2px);
                    box-shadow: 0 8px 20px rgba(102, 126, 234, 0.4);
                }

                .btn-secondary {
                    background: #e2e8f0;
                    color: #4a5568;
                }

                .btn-secondary:hover {
                    background: #cbd5e0;
                }

                .message {
                    padding: 12px 16px;
                    border-radius: 8px;
                    margin-bottom: 20px;
                    font-size: 14px;
                    display: none;
                }

                .message.success {
                    background: #c6f6d5;
                    color: #22543d;
                    border: 1px solid #9ae6b4;
                }

                .message.error {
                    background: #fed7d7;
                    color: #742a2a;
                    border: 1px solid #fc8181;
                }

                .hint {
                    font-size: 12px;
                    color: #a0aec0;
                    margin-top: 4px;
                }
            </style>
        </head>
        <body>
            <div class="container">
                <h1>⚙️ Настройки приложения</h1>
                <p class="subtitle">Конфигурация LLM и GigaChat</p>

                <div id="message" class="message"></div>

                <form id="configForm">
                    <div class="form-group">
                        <label for="llmName">LLM Name</label>
                        <input
                            type="text"
                            id="llmName"
                            name="llmName"
                            value="${currentConfig["llmName"]}"
                            placeholder="e.g., gpt-4, claude-3"
                            required
                        />
                    </div>

                    <div class="form-group">
                        <label for="llmBaseUrl">LLM Base URL</label>
                        <input
                            type="text"
                            id="llmBaseUrl"
                            name="llmBaseUrl"
                            value="${currentConfig["llmBaseUrl"]}"
                            placeholder="e.g., https://api.openai.com/v1"
                            required
                        />
                    </div>

                    <div class="form-group">
                        <label for="clientSecret">Client Secret</label>
                        <input
                            type="password"
                            id="clientSecret"
                            name="clientSecret"
                            placeholder="Оставьте пустым, если не хотите менять"
                        />
                        <div class="hint">Текущий секрет скрыт. Введите новый только при необходимости изменения.</div>
                    </div>

                    <div class="form-group">
                        <div class="switch-container">
                            <label class="switch">
                                <input
                                    type="checkbox"
                                    id="gigaChatEnabled"
                                    name="gigaChatEnabled"
                                    ${if (currentConfig["gigaChatEnabled"] == true) "checked" else ""}
                                />
                                <span class="slider"></span>
                            </label>
                            <span class="switch-label">GigaChat Enabled</span>
                        </div>
                    </div>

                    <div class="button-group">
                        <button type="button" class="btn-secondary" onclick="window.location.reload()">Отмена</button>
                        <button type="submit" class="btn-primary">Сохранить изменения</button>
                    </div>
                </form>
            </div>

            <script>
                const form = document.getElementById('configForm');
                const messageDiv = document.getElementById('message');

                // Show message
                function showMessage(text, type) {
                    messageDiv.textContent = text;
                    messageDiv.className = 'message ' + type;
                    messageDiv.style.display = 'block';

                    setTimeout(() => {
                        messageDiv.style.display = 'none';
                    }, 5000);
                }

                // Handle form submission
                form.addEventListener('submit', async (e) => {
                    e.preventDefault();

                    const llmName = document.getElementById('llmName').value.trim();
                    const llmBaseUrl = document.getElementById('llmBaseUrl').value.trim();
                    const clientSecret = document.getElementById('clientSecret').value.trim();
                    const gigaChatEnabled = document.getElementById('gigaChatEnabled').checked;

                    if (!llmName || !llmBaseUrl) {
                        showMessage('LLM Name и Base URL обязательны для заполнения', 'error');
                        return;
                    }

                    try {
                        const response = await fetch('/admin/config', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify({
                                llmName,
                                llmBaseUrl,
                                clientSecret: clientSecret || null,
                                gigaChatEnabled
                            })
                        });

                        if (response.ok) {
                            showMessage('✓ Конфигурация успешно обновлена!', 'success');
                            // Clear the password field
                            document.getElementById('clientSecret').value = '';
                        } else {
                            const error = await response.text();
                            showMessage('Ошибка обновления: ' + error, 'error');
                        }
                    } catch (error) {
                        showMessage('Ошибка: ' + error.message, 'error');
                    }
                });
            </script>
        </body>
        </html>
    """.trimIndent()
}
