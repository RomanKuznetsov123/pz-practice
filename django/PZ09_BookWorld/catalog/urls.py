from django.urls import path
from . import views

urlpatterns = [
    path('', views.index, name='index'),
    path('books/', views.BookListView.as_view(), name='books'),
    # В методичке используется url(r'^book/(?P<pk>\d+)$', ...),
    # в Django 6 функции url() уже нет, поэтому применяем path().
    path('book/<int:pk>/', views.BookDetailView.as_view(), name='book-detail'),
    path('authors/', views.AuthorListView.as_view(), name='authors'),
]
