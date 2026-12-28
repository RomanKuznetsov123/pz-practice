from django.contrib import admin
from django.urls import path
from django.urls import re_path
from firstapp import views

urlpatterns = [
    re_path(r'^about/contact/', views.contact),
    re_path(r'^about', views.about),
    re_path(r'^contact', views.contact),
    path('', views.index),
    path('admin/', admin.site.urls),

    # Пример с path(): адрес должен совпадать точно, 'about/' уже не сработает
    # path('about', views.about),
    # path('contact', views.contact),
]
