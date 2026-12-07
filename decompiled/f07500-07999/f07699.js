function f7699(arg0) {
  let str = "JS->N";
  const _console = console;
  if (arg0.type >= closure_1_5) {
    str = "N->JS";
  }
  let str2 = "";
  const combined = "" + str + " : ";
  if (arg0.module != null) {
    str2 = `${arg0.module}.`;
  }
  const sum = combined + "" + str2 + arg0.method;
  log(sum + "(" + JSON.stringify(arg0.args) + ")");
}
