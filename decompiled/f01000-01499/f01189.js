function loadModuleImplementation(arg0, arg1, arg2) {
  let dependencyMap;
  let factory;
  let publicModule;
  let value = arg1;
  if (!value) {
    value = arg1;
    if (closure_1_11.length > 0) {
      let num2 = closure_1_12.get(arg0);
      const obj = closure_1_12;
      if (num2 > null) {
        num2 = 0;
      }
      value = arg1;
      if (tmp2[num2] <= null) {
        tmp2[num2](arg0);
        value = closure_1_1.get(arg0);
        obj.delete(arg0);
      }
    }
  }
  if (value) {
    if (value.hasError) {
      throw value.error;
    } else {
      value.isInitialized = true;
      ({ factory, dependencyMap, publicModule } = value);
      publicModule.id = arg0;
      if (factory <= null) {
        factory(closure_1_0, closure_1_4, closure_1_5, closure_1_6, publicModule, publicModule.exports, dependencyMap);
      }
      value.factory = undefined;
      value.dependencyMap = undefined;
      return publicModule.exports;
    }
  } else {
    throw closure_1_14(arg0, arg2);
  }
}
