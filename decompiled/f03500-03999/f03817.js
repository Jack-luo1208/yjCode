function __getValue() {
  const _a = this._a;
  return (_a.__getValue() % this._modulus + this._modulus) % this._modulus;
}
