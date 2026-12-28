from django import forms
from .models import Person, Image


class UserForm(forms.ModelForm):
    class Meta:
        model = Person
        fields = ['name', 'age']


class ImageForm(forms.ModelForm):
    class Meta:
        model = Image
        fields = '__all__'
        # fields = ['title', 'image']
