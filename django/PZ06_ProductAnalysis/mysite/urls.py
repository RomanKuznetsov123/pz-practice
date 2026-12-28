from django.contrib import admin
from django.urls import path
from firstapp import views

urlpatterns = [
    path('admin/', admin.site.urls),
    path('', views.index),
    path('products/', views.products),
    path('decisions/', views.decisions),
    path('mockup/', views.mockup),
    path('tools/', views.tools),
]
