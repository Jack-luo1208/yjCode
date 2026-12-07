function addListener(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  const obj = closure_0[arg0];
  obj.add(arg1);
  return () => { /* body not rendered: F9212 */ };
}
