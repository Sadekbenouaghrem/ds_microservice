from django.apps import AppConfig

class UsersConfig(AppConfig):
    default_auto_field = 'django.db.models.BigAutoField'
    name = 'users'

    def ready(self):
        from django.conf import settings
        if not settings.DEBUG:  # In Docker, register
            from .views import register_with_eureka
            import threading
           # threading.Thread(target=register_with_eureka).start()