function value(arg0) {
  this._writeAlgorithm = undefined;
  this._closeAlgorithm = undefined;
  this._abortAlgorithm = undefined;
  this._strategySizeAlgorithm = undefined;
  return this._abortAlgorithm(arg0);
}
