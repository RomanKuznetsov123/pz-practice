from django.urls import path

from .views import ArticleView

app_name = "articles"

# app_name поможет потом делать reverse
urlpatterns = [
    path('articles/', ArticleView.as_view()),
    path('articles/<int:pk>', ArticleView.as_view()),
]
