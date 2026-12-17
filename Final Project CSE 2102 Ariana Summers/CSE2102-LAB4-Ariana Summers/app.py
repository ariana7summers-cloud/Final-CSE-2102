from flask import Flask, request, jsonify 
app = Flask(__name__)

def is_prime(num):
    if num <= 1:
        return False
    for i in range (2, int(num**0.5) + 1):
        if num % i == 0:
            return False
    return True
def trial_division(n):
    factors = []

    while n % 2 == 0:
        factors.append(2)
        n //= 2

    p = 3
    while p * p <= n:
        while n % p == 0:
            factors.append(p)
            n //= p
        p += 2
    if n > 1:
        factors.append(n)
    return factors
@app.route('/', methods=['GET'])
@app.route('/', methods=['GET'])
def root():
    print(f"Hello at the root")
    return jsonify({'main endpoint': 'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
    data = request.json
    name = data.get('name', 'Guest')
    return jsonify({'message': f'Hello {name}'})

@app.route('/submit', methods=['POST'])
def submit():
    data = request.json
    name = data.get('name')
    address = data.get('address')
    print(f"You entered: Name={name}, Address={address}")
    return jsonify({'message': f'You sent name: {name} and address: {address}'})
#CODE FOR THE LAB BELOW NEW BACK END ENDPOINT
#curl -X POST -H "Content-Type: application/json" -d "{\"inINT\": 12}" http://localhost:5000/factor
@app.route('/factor', methods=['POST'])
def factor():
    data = request.json
    inINT = data.get('inINT')

    if inINT is None:
        return jsonify({'error': 'Missing inINT'}), 400

    if is_prime(inINT):
        result = [inINT]
    else:
        result = [1] + trial_division(inINT)
    return jsonify({'inINT': inINT, 'factors': result})

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000, debug=True)
    
