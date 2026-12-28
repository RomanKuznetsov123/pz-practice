from django.shortcuts import render
from django.http import *


# Create your views here.

def index(request):
    cat = ["Ноутбуки", "Принтеры", "Сканеры", "Диски", "Шнуры"]
    data = {"age": 50, "cat": cat}
    return render(request, "firstapp/index.html", context=data)


def about(request):
    return render(request, "firstapp/about.html")
