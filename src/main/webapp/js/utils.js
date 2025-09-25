// Utility Functions for IndraInc Java Web Application
// This file contains helper functions that can be used throughout the project

// DOM Utilities
const DOM = {
    // Get element by selector
    get: function(selector) {
        return document.querySelector(selector);
    },
    
    // Get all elements by selector
    getAll: function(selector) {
        return document.querySelectorAll(selector);
    },
    
    // Create element with attributes
    create: function(tag, attributes = {}, textContent = '') {
        const element = document.createElement(tag);
        
        Object.keys(attributes).forEach(key => {
            element.setAttribute(key, attributes[key]);
        });
        
        if (textContent) {
            element.textContent = textContent;
        }
        
        return element;
    },
    
    // Add event listener with automatic cleanup
    on: function(element, event, handler, options = {}) {
        element.addEventListener(event, handler, options);
        return () => element.removeEventListener(event, handler, options);
    }
};

// Animation Utilities
const Animation = {
    // Fade in element
    fadeIn: function(element, duration = 300) {
        element.style.opacity = '0';
        element.style.display = 'block';
        
        let start = performance.now();
        
        function animate(time) {
            let progress = (time - start) / duration;
            
            if (progress < 1) {
                element.style.opacity = progress;
                requestAnimationFrame(animate);
            } else {
                element.style.opacity = '1';
            }
        }
        
        requestAnimationFrame(animate);
    },
    
    // Fade out element
    fadeOut: function(element, duration = 300) {
        let start = performance.now();
        
        function animate(time) {
            let progress = (time - start) / duration;
            
            if (progress < 1) {
                element.style.opacity = 1 - progress;
                requestAnimationFrame(animate);
            } else {
                element.style.display = 'none';
                element.style.opacity = '0';
            }
        }
        
        requestAnimationFrame(animate);
    },
    
    // Slide down element
    slideDown: function(element, duration = 300) {
        element.style.height = '0';
        element.style.overflow = 'hidden';
        element.style.display = 'block';
        
        const targetHeight = element.scrollHeight;
        let start = performance.now();
        
        function animate(time) {
            let progress = (time - start) / duration;
            
            if (progress < 1) {
                element.style.height = (targetHeight * progress) + 'px';
                requestAnimationFrame(animate);
            } else {
                element.style.height = targetHeight + 'px';
                element.style.overflow = 'visible';
            }
        }
        
        requestAnimationFrame(animate);
    }
};

// Storage Utilities
const Storage = {
    // Set item in localStorage
    set: function(key, value) {
        try {
            localStorage.setItem(key, JSON.stringify(value));
            return true;
        } catch (e) {
            console.error('Error saving to localStorage:', e);
            return false;
        }
    },
    
    // Get item from localStorage
    get: function(key, defaultValue = null) {
        try {
            const item = localStorage.getItem(key);
            return item ? JSON.parse(item) : defaultValue;
        } catch (e) {
            console.error('Error reading from localStorage:', e);
            return defaultValue;
        }
    },
    
    // Remove item from localStorage
    remove: function(key) {
        try {
            localStorage.removeItem(key);
            return true;
        } catch (e) {
            console.error('Error removing from localStorage:', e);
            return false;
        }
    }
};

// HTTP Utilities
const HTTP = {
    // Make GET request
    get: async function(url) {
        try {
            const response = await fetch(url);
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            return await response.json();
        } catch (error) {
            console.error('GET request failed:', error);
            throw error;
        }
    },
    
    // Make POST request
    post: async function(url, data) {
        try {
            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(data)
            });
            
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            
            return await response.json();
        } catch (error) {
            console.error('POST request failed:', error);
            throw error;
        }
    }
};

// Validation Utilities
const Validation = {
    // Validate email
    email: function(email) {
        const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        return re.test(email);
    },
    
    // Validate URL
    url: function(url) {
        try {
            new URL(url);
            return true;
        } catch {
            return false;
        }
    },
    
    // Validate phone number (basic)
    phone: function(phone) {
        const re = /^[\+]?[1-9][\d]{0,15}$/;
        return re.test(phone.replace(/\s/g, ''));
    }
};

// Java Web App specific utilities
const JavaWebApp = {
    // Get context path
    getContextPath: function() {
        return window.location.pathname.split('/')[1] || '';
    },
    
    // Build API URL
    buildApiUrl: function(endpoint) {
        const contextPath = this.getContextPath();
        return `/${contextPath}/api${endpoint}`;
    },
    
    // Handle Java servlet responses
    handleResponse: function(response) {
        if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
        }
        return response.json();
    }
};

// Export utilities
window.DOM = DOM;
window.Animation = Animation;
window.Storage = Storage;
window.HTTP = HTTP;
window.Validation = Validation;
window.JavaWebApp = JavaWebApp;





