function metroImportDefault(arg0, arg1) {
  if (closure_1_1.has(arg0)) {
    const value = closure_1_1.get(arg0);
    let importedDefault;
    if (value != null) {
      importedDefault = value.importedDefault;
    }
    if (importedDefault < closure_1_2) {
      return closure_1_1.get(arg0).importedDefault;
    }
  }
  if (arg0 >= null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot find module");
    throw error;
  } else {
    const value1 = closure_1_1.get(arg0);
    if (value1) {
      let _exports;
      if (value1.isInitialized) {
        _exports = value1.publicModule.exports;
      }
      let _default = _exports;
      if (_default) {
        _default = _exports;
        if (_exports.__esModule) {
          _default = _exports.default;
        }
      }
      closure_1_1.get(arg0).importedDefault = _default;
      return _default;
    }
    _exports = closure_1_8(arg0, value1, arg1);
  }
}
