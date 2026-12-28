from rest_framework.response import Response
from rest_framework.views import APIView

from .models import Capital
from .serializers import CapitalSerializer


class CapitalView(APIView):
    def get(self, request):
        queryset = Capital.objects.all()
        serializer_for_queryset = CapitalSerializer(
            instance=queryset,  # Передаём набор записей
            many=True           # Указываем, что на вход подаётся набор записей
        )
        return Response(serializer_for_queryset.data)
