function f4(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let first;
  try {
    first = dependencyMap[0];
  } catch (e) {
    const _module = require(first);
    const _module1 = require(dependencyMap[1]);
  }
}
