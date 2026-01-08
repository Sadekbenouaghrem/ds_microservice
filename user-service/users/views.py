from rest_framework.views import APIView
from rest_framework.response import Response
from rest_framework import status
from rest_framework.permissions import AllowAny, IsAuthenticated
from rest_framework_simplejwt.tokens import RefreshToken
from .serializers import LoginSerializer, UserSerializer
import requests
import os

# === Enregistrement Eureka (appel au démarrage) ===
def register_with_eureka():
    import os
    # Ne s'exécute qu'au runtime, PAS pendant le build (ex: migrate)
    if os.environ.get('RUN_MAIN') != 'true':
        return  # Évite l'appel pendant manage.py migrate
    
    import requests
    eureka_url = "http://eureka:8761/eureka"
    payload = { ... }  # (garde le reste identique)
    try:
        requests.post(...)
        print("✅ Registered with Eureka")
    except Exception as e:
        print("⚠️ Eureka registration failed (normal during build):", e)
    try:
        requests.post(
            f"{eureka_url}/apps/USER-SERVICE",
            json=payload,
            headers={"Content-Type": "application/json"}
        )
        print("✅ Registered with Eureka")
    except Exception as e:
        print("❌ Failed to register with Eureka:", e)

class HealthCheckView(APIView):
    permission_classes = [AllowAny]
    def get(self, request):
        return Response({"status": "UP"})

class LoginView(APIView):
    permission_classes = [AllowAny]

    def post(self, request):
        serializer = LoginSerializer(data=request.data)
        if serializer.is_valid():
            user = serializer.validated_data['user']
            refresh = RefreshToken.for_user(user)
            return Response({
                'access': str(refresh.access_token),
                'refresh': str(refresh),
                'user': UserSerializer(user).data
            })
        return Response(serializer.errors, status=status.HTTP_400_BAD_REQUEST)

class MeView(APIView):
    permission_classes = [IsAuthenticated]

    def get(self, request):
        serializer = UserSerializer(request.user)
        return Response(serializer.data)