function getCallableModule(arg0) {
  let tmpResult = null;
  if (this._lazyCallableModules[arg0]) {
    tmpResult = tmp();
  }
  return tmpResult;
}
