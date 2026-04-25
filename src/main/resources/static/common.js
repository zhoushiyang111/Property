let sessionTimeout = 30 * 60 * 1000;
let warningTime = 5 * 60 * 1000;
let lastActivityTime = Date.now();
let sessionTimer = null;
let warningTimer = null;
let isLoggedIn = false;

function initSessionTimeout(isUserLoggedIn) {
    isLoggedIn = isUserLoggedIn;
    if (!isLoggedIn) {
        return;
    }
    
    resetActivityTimer();
    
    document.addEventListener('mousemove', resetActivityTimer);
    document.addEventListener('keydown', resetActivityTimer);
    document.addEventListener('click', resetActivityTimer);
    document.addEventListener('scroll', resetActivityTimer);
}

function resetActivityTimer() {
    if (!isLoggedIn) return;
    
    lastActivityTime = Date.now();
    
    if (sessionTimer) {
        clearTimeout(sessionTimer);
    }
    if (warningTimer) {
        clearTimeout(warningTimer);
    }
    
    warningTimer = setTimeout(showTimeoutWarning, sessionTimeout - warningTime);
    sessionTimer = setTimeout(logoutDueToTimeout, sessionTimeout);
}

function showTimeoutWarning() {
    if (!isLoggedIn) return;
    
    const timeLeft = Math.ceil(warningTime / 1000 / 60);
    
    showConfirmModal(
        '会话即将过期',
        `您的登录会话将在 ${timeLeft} 分钟后过期。\n点击"延长会话"可以继续使用系统。`,
        '延长会话',
        '退出登录',
        function() {
            resetActivityTimer();
            hideConfirmModal();
        },
        function() {
            window.location.href = '/login/logout';
        }
    );
}

function logoutDueToTimeout() {
    if (!isLoggedIn) return;
    
    hideConfirmModal();
    
    const overlay = document.createElement('div');
    overlay.id = 'timeoutOverlay';
    overlay.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background: rgba(0, 0, 0, 0.7);
        display: flex;
        justify-content: center;
        align-items: center;
        z-index: 9999;
    `;
    overlay.innerHTML = `
        <div style="background: white; padding: 30px; border-radius: 8px; text-align: center; max-width: 400px;">
            <h3 style="color: #e74c3c; margin-bottom: 15px;">
                <i class="bi bi-exclamation-triangle"></i> 会话已过期
            </h3>
            <p style="color: #666; margin-bottom: 20px;">
                由于长时间未操作，您的登录会话已过期。<br>
                请重新登录后继续使用系统。
            </p>
            <a href="/login" class="btn btn-primary">
                <i class="bi bi-box-arrow-in-right"></i> 前往登录
            </a>
        </div>
    `;
    document.body.appendChild(overlay);
}

function showConfirmModal(title, message, confirmText, cancelText, onConfirm, onCancel) {
    let modal = document.getElementById('customConfirmModal');
    if (modal) {
        modal.remove();
    }
    
    modal = document.createElement('div');
    modal.id = 'customConfirmModal';
    modal.className = 'modal fade show';
    modal.style.display = 'block';
    modal.style.backgroundColor = 'rgba(0,0,0,0.5)';
    
    modal.innerHTML = `
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header" style="border-bottom: none;">
                    <h5 class="modal-title">
                        <i class="bi bi-question-circle" style="color: #3498db;"></i> 
                        ${title}
                    </h5>
                    <button type="button" class="btn-close" id="modalCloseBtn"></button>
                </div>
                <div class="modal-body" style="padding-top: 0; white-space: pre-line;">
                    ${message}
                </div>
                <div class="modal-footer" style="border-top: none;">
                    <button type="button" class="btn btn-secondary" id="modalCancelBtn">
                        <i class="bi bi-x-circle"></i> ${cancelText || '取消'}
                    </button>
                    <button type="button" class="btn btn-primary" id="modalConfirmBtn">
                        <i class="bi bi-check-circle"></i> ${confirmText || '确认'}
                    </button>
                </div>
            </div>
        </div>
    `;
    
    document.body.appendChild(modal);
    document.body.style.overflow = 'hidden';
    
    const confirmBtn = document.getElementById('modalConfirmBtn');
    const cancelBtn = document.getElementById('modalCancelBtn');
    const closeBtn = document.getElementById('modalCloseBtn');
    
    const cleanup = function() {
        modal.remove();
        document.body.style.overflow = 'auto';
    };
    
    confirmBtn.onclick = function() {
        cleanup();
        if (onConfirm) onConfirm();
    };
    
    cancelBtn.onclick = function() {
        cleanup();
        if (onCancel) onCancel();
    };
    
    closeBtn.onclick = function() {
        cleanup();
        if (onCancel) onCancel();
    };
}

function hideConfirmModal() {
    const modal = document.getElementById('customConfirmModal');
    if (modal) {
        modal.remove();
        document.body.style.overflow = 'auto';
    }
}

function confirmDelete(itemName) {
    return new Promise((resolve) => {
        showConfirmModal(
            '确认删除',
            `确定要删除${itemName || '该记录'}吗？\n\n此操作不可撤销！`,
            '确认删除',
            '取消',
            function() {
                resolve(true);
            },
            function() {
                resolve(false);
            }
        );
    });
}

function confirmPayment(amount, itemName) {
    return new Promise((resolve) => {
        showConfirmModal(
            '确认缴费',
            `确认缴纳 ${itemName || '费用'}？\n\n金额：${amount || '待确认'}元\n\n此操作将更新缴费状态。`,
            '确认缴费',
            '取消',
            function() {
                resolve(true);
            },
            function() {
                resolve(false);
            }
        );
    });
}

function confirmComplete() {
    return new Promise((resolve) => {
        showConfirmModal(
            '确认完成',
            '确认将此服务标记为已完成？\n\n此操作将更新服务状态为"已完成"。',
            '确认完成',
            '取消',
            function() {
                resolve(true);
            },
            function() {
                resolve(false);
            }
        );
    });
}

function confirmLogout() {
    return new Promise((resolve) => {
        showConfirmModal(
            '确认退出',
            '确定要退出登录吗？',
            '确认退出',
            '取消',
            function() {
                window.location.href = '/login/logout';
                resolve(true);
            },
            function() {
                resolve(false);
            }
        );
    });
    return false;
}

function handleDeleteClick(event, itemName) {
    event.preventDefault();
    const link = event.currentTarget;
    const href = link.href;
    
    confirmDelete(itemName).then((result) => {
        if (result) {
            window.location.href = href;
        }
    });
    
    return false;
}

function handlePaymentSubmit(event, form, amount, itemName) {
    event.preventDefault();
    
    confirmPayment(amount, itemName).then((result) => {
        if (result) {
            form.submit();
        }
    });
    
    return false;
}

function handleCompleteSubmit(event, form) {
    event.preventDefault();
    
    confirmComplete().then((result) => {
        if (result) {
            form.submit();
        }
    });
    
    return false;
}