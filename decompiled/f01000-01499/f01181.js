function define(arg0, arg1, arg2) {
  if (!closure_1_1.has(arg1)) {
    const obj = { dependencyMap: null, factory: null, hasError: false, importedAll: null, importedDefault: null, isInitialized: false, publicModule: null };
    obj.dependencyMap = arg2;
    obj.factory = arg0;
    obj.importedAll = closure_1_2;
    obj.importedDefault = closure_1_2;
    const obj1 = { exports: null };
    obj1.exports = {};
    obj.publicModule = obj1;
    const result = closure_1_1.set(arg1, obj);
  }
}
