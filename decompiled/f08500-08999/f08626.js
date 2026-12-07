function f8626(arg0, arg1) {
  const match = arg1.match(/^(?:[^\\()])*?\(([^\\/]+)\)/);
  let tmp2;
  if (match != null) {
    tmp2 = match[1];
  }
  if (tmp2 > null) {
    arg0.push(arg1);
  }
  return arg0;
}
