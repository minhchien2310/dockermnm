import os
from flask import Flask, jsonify
from pymongo import MongoClient

app = Flask(__name__)

mongo_uri = os.getenv("MONGO_URI", "mongodb://mongo-python:27017/")
db_name = os.getenv("MONGO_DB", "python_db")
client = MongoClient(mongo_uri)
db = client[db_name]

if db.products.count_documents({}) == 0:
    db.products.insert_many([
        {"id": 1, "name": "Laptop Dell XPS", "price": 28000000},
        {"id": 2, "name": "Ban phim co Keychron", "price": 2100000},
    ])

@app.route("/")
def get_products():
    products = list(db.products.find({}, {"_id": 0}))
    return jsonify({
        "service": "Project 2 - Python + MongoDB",
        "data": products
    })

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)