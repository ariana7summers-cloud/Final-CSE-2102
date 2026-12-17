import unittest 
import json
from app import app, is_prime, trial_division

class FlaskTestCase(unittest.TestCase):
    def setUp(self):
        self.app = app.test_client()
        self.app.testing = True
    def test_is_prime(self):
        self.assertTrue(is_prime(7))
        self.assertFalse(is_prime(12))
    def test_trial_division(self):
        self.assertEqual(trial_division(12), [2, 2, 3])
        self.assertEqual(trial_division(360), [2, 2, 2, 3, 3, 5])
    def test_factor_endpoint_composite(self):
        response = self.app.post('/factor', data=json.dumps({'inINT': 12}), content_type='application/json')
        data = json.loads(response.get_data(as_text=True))
        self.assertEqual(response.status_code, 200)
        self.assertEqual(data['factors'], [1, 2, 2, 3])
    def test_factor_endpoint_prime(self):
        response = self.app.post('/factor', data=json.dumps({'inINT': 7}), content_type='application/json')
        data = json.loads(response.get_data(as_text=True))
        self.assertEqual(response.status_code, 200)
        self.assertEqual(data['factors'], [7])