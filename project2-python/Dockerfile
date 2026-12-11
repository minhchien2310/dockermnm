FROM python:3.10-slim

WORKDIR /app

RUN pip install --no-cache-dir flask==2.3.3 pymongo==4.6.3

EXPOSE 5000

CMD ["python", "app.py"]