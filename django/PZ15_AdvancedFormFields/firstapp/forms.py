from django import forms


class UserForm(forms.Form):
    name = forms.CharField(label="Имя клиента", min_length=3,
                           help_text="Не менее 3-х символов",
                           widget=forms.TextInput(attrs={"class": "myfield"}))
    age = forms.IntegerField(label="Возраст клиента",
                             min_value=1, max_value=120,
                             help_text="От 1 до 120 лет",
                             widget=forms.NumberInput(attrs={"class": "myfield"}))
    required_css_class = "field"
    error_css_class = "error"


class ComplexForm(forms.Form):
    combo_text = forms.ComboField(label="Введите данные",
                                  fields=[
                                      forms.CharField(max_length=20),
                                      forms.EmailField()])
    multi_text = forms.MultiValueField(label="Комплексное поле",
                                       fields=(
                                           forms.CharField(max_length=20),
                                           forms.EmailField()))
    date_time = forms.SplitDateTimeField(label="Введите дату и время")
