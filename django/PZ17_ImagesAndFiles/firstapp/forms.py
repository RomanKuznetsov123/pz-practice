from django import forms
from .models import Person, Image, File, VideoFile, AudioFile


class UserForm(forms.ModelForm):
    class Meta:
        model = Person
        fields = ['name', 'age']


class ImageForm(forms.ModelForm):
    class Meta:
        model = Image
        fields = '__all__'
        # fields = ['title', 'image']


class FileForm(forms.ModelForm):
    class Meta:
        model = File
        fields = '__all__'


class VideoForm(forms.ModelForm):
    class Meta:
        model = VideoFile
        fields = '__all__'


class AudioForm(forms.ModelForm):
    class Meta:
        model = AudioFile
        fields = '__all__'
