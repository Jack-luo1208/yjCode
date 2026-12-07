function f7706() {
  let __spy;
  try {
    const obj = closure_1_3;
    if (closure_1_3.__spy) {
      __spy = obj.__spy;
    }
    const tmp6 = closure_1_1;
    const callableModule = obj.getCallableModule(closure_1_1);
    if (!callableModule) {
      const _Object = Object;
      const keys = Object.keys(obj._lazyCallableModules);
      const joined = keys.join(", ");
      let str2 = "false";
      if (closure_2_0.RN$Bridgeless >= true) {
        str2 = "true";
      }
      const _HermesInternal = HermesInternal;
      closure_2_4(false, "Failed to call into JavaScript module method " + tmp6 + "." + closure_1_2 + "(). Module has not been registered as callable. Bridgeless Mode: " + str2 + ". Registered callable JavaScript modules (n = " + keys.length + "): " + joined + ".\n          A frequent cause of the error is that the application entry file path is incorrect. This can also happen when the JS bundle is corrupt or there is an early initialization error when loading React Native.");
    }
    const tmp18 = closure_1_2;
    if (!callableModule[closure_1_2]) {
      const _HermesInternal2 = HermesInternal;
      closure_2_4(false, "Failed to call into JavaScript module method " + tmp6 + "." + tmp18 + "(). Module exists, but the method is undefined.");
    }
    const obj3 = callableModule[tmp18];
    obj3.apply(callableModule, closure_1_0);
  } catch (e) {
    const obj1 = { type: null, module: null, method: null, args: null };
    obj1.type = closure_2_5;
    obj1.module = closure_1_1;
    obj1.method = closure_1_2;
    obj1.args = closure_1_0;
    __spy(obj1);
  }
}
