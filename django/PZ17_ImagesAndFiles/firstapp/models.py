from django.db import models


# Связь "многие ко многим": много курсов - много студентов
class Course(models.Model):
    name = models.CharField(max_length=30)

    def __str__(self):
        return self.name


class Student(models.Model):
    name = models.CharField(max_length=30)
    courses = models.ManyToManyField(Course)

    def __str__(self):
        return self.name


# Связь "один к одному": пользователь - его учётные данные
class User(models.Model):
    name = models.CharField(max_length=20)

    def __str__(self):
        return self.name


class Account(models.Model):
    login = models.CharField(max_length=20)
    password = models.CharField(max_length=20)
    user = models.OneToOneField(User,
                                on_delete=models.CASCADE,
                                primary_key=True)

    def __str__(self):
        return self.login


# Модель клиента для работы с формами
class Person(models.Model):
    name = models.CharField(max_length=20,
                            verbose_name="Имя клиента")
    age = models.IntegerField(verbose_name="Возраст клиента")
    object_person = models.Manager()
    DoesNotExist = models.Manager

    def __str__(self):
        return self.name


# Загрузка изображений
class Image(models.Model):
    title = models.CharField(max_length=100, null=False,
                             verbose_name="Описание изображения",)
    image = models.ImageField(upload_to='images',
                              verbose_name="Файл с изображением",
                              null=True, blank=True)
    obj_img = models.Manager()

    def __str__(self):
        return self.title


# Загрузка файлов
class File(models.Model):
    title = models.CharField(max_length=100,
                             verbose_name="Описание файла",)
    file = models.FileField(upload_to='files',
                            verbose_name="Файл PDF",
                            null=True, blank=True)

    def __str__(self):
        return self.title


# Загрузка видео файлов
class VideoFile(models.Model):
    title = models.CharField(max_length=100,
                             verbose_name="Описание файла",)
    file = models.FileField(upload_to='videos',
                            verbose_name="Видео файл",
                            null=True, blank=True)
    obj_video = models.Manager()

    def __str__(self):
        return self.title


# Загрузка аудио файлов
class AudioFile(models.Model):
    title = models.CharField(max_length=100,
                             verbose_name="Описание файла",)
    file = models.FileField(upload_to='audios',
                            verbose_name="Аудио файл",
                            null=True, blank=True)
    obj_audio = models.Manager()

    def __str__(self):
        return self.title
