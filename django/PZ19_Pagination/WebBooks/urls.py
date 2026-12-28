"""
URL configuration for WebBooks project.
"""
from django.contrib import admin
from django.urls import path, include
# добавлено для работы с медиа файлами
from django.conf import settings
from django.conf.urls.static import static

urlpatterns = [
    path('admin/', admin.site.urls),
    path('catalog/', include('catalog.urls')),
    path('accounts/', include('django.contrib.auth.urls')),
]

# добавлено для работы с медиа файлами локально
if settings.DEBUG:
    urlpatterns += static(settings.MEDIA_URL,
                          document_root=settings.MEDIA_ROOT)
