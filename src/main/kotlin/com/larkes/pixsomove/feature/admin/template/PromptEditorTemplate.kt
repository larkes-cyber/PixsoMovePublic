package com.larkes.pixsomove.feature.admin.template

fun promptEditorTemplate(currentPrompt: String): String {
    return """
        <!DOCTYPE html>
        <html lang="en">
        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>System Prompt Editor</title>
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

                textarea {
                    width: 100%;
                    min-height: 200px;
                    padding: 16px;
                    border: 2px solid #e2e8f0;
                    border-radius: 8px;
                    font-size: 14px;
                    font-family: 'Monaco', 'Courier New', monospace;
                    color: #2d3748;
                    resize: vertical;
                    transition: border-color 0.3s ease;
                }

                textarea:focus {
                    outline: none;
                    border-color: #667eea;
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

                .char-count {
                    text-align: right;
                    color: #a0aec0;
                    font-size: 12px;
                    margin-top: 6px;
                }

                .history-section {
                    margin-top: 30px;
                }

                .history-title {
                    color: #4a5568;
                    font-size: 14px;
                    font-weight: 500;
                    margin-bottom: 12px;
                }

                .history-list {
                    display: flex;
                    flex-direction: column;
                    gap: 10px;
                }

                .history-item {
                    background: #f7fafc;
                    border: 1px solid #e2e8f0;
                    border-radius: 8px;
                    padding: 12px;
                    cursor: pointer;
                    transition: all 0.2s ease;
                }

                .history-item:hover {
                    background: #edf2f7;
                    border-color: #cbd5e0;
                    transform: translateX(4px);
                }

                .history-item-timestamp {
                    color: #a0aec0;
                    font-size: 11px;
                    margin-bottom: 6px;
                }

                .history-item-content {
                    color: #4a5568;
                    font-size: 13px;
                    font-family: 'Monaco', 'Courier New', monospace;
                    white-space: nowrap;
                    overflow: hidden;
                    text-overflow: ellipsis;
                }

                .history-empty {
                    text-align: center;
                    color: #a0aec0;
                    font-size: 13px;
                    padding: 20px;
                }
            </style>
        </head>
        <body>
            <div class="container">
                <h1>🤖 Изменение системного промпта</h1>
                <p class="subtitle">Для системы генерации кода по макетам Pixso</p>

                <div id="message" class="message"></div>

                <form id="promptForm">
                    <div class="form-group">
                        <label for="prompt">System Prompt</label>
                        <textarea
                            id="prompt"
                            name="prompt"
                            placeholder="Enter the system prompt for the AI..."
                            required
                        >$currentPrompt</textarea>
                        <div class="char-count">
                            <span id="charCount">0</span> characters
                        </div>
                    </div>

                    <div class="button-group">
                        <button type="button" class="btn-secondary" onclick="resetPrompt()">Reset</button>
                        <button type="submit" class="btn-primary">Save Changes</button>
                    </div>
                </form>

                <div class="history-section">
                    <div class="history-title">📜 История изменений (последние 5)</div>
                    <div id="historyList" class="history-list">
                        <div class="history-empty">Загрузка истории...</div>
                    </div>
                </div>
            </div>

            <script>
                const form = document.getElementById('promptForm');
                const textarea = document.getElementById('prompt');
                const charCount = document.getElementById('charCount');
                const messageDiv = document.getElementById('message');
                const historyList = document.getElementById('historyList');
                const originalPrompt = textarea.value;

                // Update character count
                function updateCharCount() {
                    charCount.textContent = textarea.value.length;
                }

                updateCharCount();
                textarea.addEventListener('input', updateCharCount);

                // Show message
                function showMessage(text, type) {
                    messageDiv.textContent = text;
                    messageDiv.className = 'message ' + type;
                    messageDiv.style.display = 'block';

                    setTimeout(() => {
                        messageDiv.style.display = 'none';
                    }, 5000);
                }

                // Reset prompt
                function resetPrompt() {
                    textarea.value = originalPrompt;
                    updateCharCount();
                }

                // Load history
                async function loadHistory() {
                    try {
                        const response = await fetch('/admin/prompt/history');
                        if (response.ok) {
                            const history = await response.json();
                            displayHistory(history);
                        } else {
                            historyList.innerHTML = '<div class="history-empty">Не удалось загрузить историю</div>';
                        }
                    } catch (error) {
                        historyList.innerHTML = '<div class="history-empty">Ошибка загрузки истории</div>';
                    }
                }

                // Display history
                function displayHistory(history) {
                    if (history.length === 0) {
                        historyList.innerHTML = '<div class="history-empty">История изменений пуста</div>';
                        return;
                    }

                    historyList.innerHTML = '';
                    history.forEach(item => {
                        const historyItem = document.createElement('div');
                        historyItem.className = 'history-item';
                        historyItem.dataset.prompt = item.prompt;

                        const timestamp = document.createElement('div');
                        timestamp.className = 'history-item-timestamp';
                        timestamp.textContent = item.timestamp;

                        const content = document.createElement('div');
                        content.className = 'history-item-content';
                        content.textContent = item.prompt;

                        historyItem.appendChild(timestamp);
                        historyItem.appendChild(content);

                        historyItem.addEventListener('click', () => {
                            loadHistoryItem(item.prompt);
                        });

                        historyList.appendChild(historyItem);
                    });
                }

                // Load history item into textarea
                function loadHistoryItem(prompt) {
                    textarea.value = prompt;
                    updateCharCount();
                    textarea.focus();
                    showMessage('Промпт загружен из истории', 'success');
                }

                // Handle form submission
                form.addEventListener('submit', async (e) => {
                    e.preventDefault();

                    const prompt = textarea.value.trim();
                    if (!prompt) {
                        showMessage('Prompt cannot be empty', 'error');
                        return;
                    }

                    try {
                        const response = await fetch('/admin/prompt', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/json'
                            },
                            body: JSON.stringify({ prompt })
                        });

                        if (response.ok) {
                            showMessage('✓ Системный промпт успешно обновлен!', 'success');
                            // Reload history after successful update
                            setTimeout(() => loadHistory(), 500);
                        } else {
                            const error = await response.text();
                            showMessage('Ошибка обновления: ' + error, 'error');
                        }
                    } catch (error) {
                        showMessage('Ошибка: ' + error.message, 'error');
                    }
                });

                // Load history on page load
                loadHistory();
            </script>
        </body>
        </html>
    """.trimIndent()
}
