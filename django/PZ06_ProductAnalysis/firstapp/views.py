from django.shortcuts import render


# Create your views here.

def index(request):
    return render(request, "firstapp/index.html")


def products(request):
    return render(request, "firstapp/products.html")


def decisions(request):
    return render(request, "firstapp/decisions.html")


def mockup(request):
    return render(request, "firstapp/mockup.html")


def tools(request):
    return render(request, "firstapp/tools.html")
