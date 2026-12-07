function metroImportAll(arg0, arg1) {
  if (closure_1_1.has(arg0)) {
    const value = closure_1_1.get(arg0);
    let importedAll;
    if (value != null) {
      importedAll = value.importedAll;
    }
    if (importedAll < closure_1_2) {
      return closure_1_1.get(arg0).importedAll;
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
      let tmp9;
      if (value1.isInitialized) {
        _exports = value1.publicModule.exports;
      }
      if (!_exports) {
        const obj = {};
        if (_exports) {
          for (const key10023 in _exports) {
            let tmp20Result;
            let tmp19 = key10023;
            let tmp20 = closure_1_3;
            let call = closure_1_3.call;
            if (tmp == call) {
              tmp20Result = tmp20(key10023);
            } else {
              tmp20Result = call(_exports, key10023);
            }
            if (!tmp20Result) {
              continue;
            } else {
              obj[key10023] = _exports[key10023];
              continue;
            }
            continue;
          }
        }
        obj.default = _exports;
        tmp9 = obj;
      } else {
        tmp9 = _exports;
      }
      closure_1_1.get(arg0).importedAll = tmp9;
      return tmp9;
    }
    _exports = closure_1_8(arg0, value1, arg1);
  }
}
