function getNamedContext(arg0, arg1) {
  const obj = globalThis[closure_1_4];
  const value = obj.get(arg0);
  const tmp = closure_1_4;
  if (value) {
    return value;
  } else {
    const obj2 = closure_1_2();
    const context = obj2.createContext(arg1);
    context.displayName = arg0;
    const _globalThis = globalThis;
    const obj3 = globalThis[tmp];
    const result = obj3.set(arg0, context);
    return context;
  }
}
