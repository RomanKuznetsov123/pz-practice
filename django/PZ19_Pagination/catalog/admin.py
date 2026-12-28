from django.contrib import admin
from django.utils.html import format_html
from .models import Author, Book, Genre, Language, Status, BookInstance


class BooksInstanceInline(admin.TabularInline):
    model = BookInstance


@admin.register(Author)
class AuthorAdmin(admin.ModelAdmin):
    list_display = ('first_name', 'last_name', 'date_of_birth',
                    'date_of_death', 'show_photo')
    fields = ['first_name', 'last_name', ('date_of_birth', 'date_of_death'),
              'photo', 'about']
    readonly_fields = ["show_photo"]

    def show_photo(self, obj):
        if obj.photo:
            return format_html('<a href="{}"><img src="{}" '
                               'style="max-height:100px;" /></a>',
                               obj.photo.url, obj.photo.url)
        return "нет фото"

    show_photo.short_description = 'Фото'


@admin.register(Book)
class BookAdmin(admin.ModelAdmin):
    list_display = ('title', 'genre', 'language', 'display_author',
                    'show_photo')
    list_filter = ('genre', 'author')
    readonly_fields = ["show_photo"]
    inlines = [BooksInstanceInline]

    def show_photo(self, obj):
        if obj.photo:
            return format_html('<a href="{}"><img src="{}" '
                               'style="max-height:100px;" /></a>',
                               obj.photo.url, obj.photo.url)
        return "нет фото"

    show_photo.short_description = 'Обложка'


@admin.register(BookInstance)
class BookInstanceAdmin(admin.ModelAdmin):
    list_display = ('book', 'status', 'borrower', 'due_back', 'id')
    list_filter = ('status', 'due_back')

    fieldsets = (
        ('Экземпляр книги', {
            'fields': ('book', 'imprint', 'inv_nom')
        }),
        ('Статус и окончание его действия', {
            'fields': ('status', 'due_back', 'borrower')
        }),
    )


admin.site.register(Genre)
admin.site.register(Language)
admin.site.register(Status)
