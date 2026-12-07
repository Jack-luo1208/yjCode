function f3253(arg0, arg1) {
  let structuredCloneResult;
  const tmp = arg1;
  if (!tmp) {
    const _structuredClone = structuredClone;
    structuredCloneResult = structuredClone(arg0);
  } else {
    structuredCloneResult = closure_1_0(closure_1_1(arg0, arg1));
  }
  return structuredCloneResult;
}
