from django.urls import path

from .views import CapitalView

urlpatterns = [
    path('capitals/', CapitalView.as_view()),
]
