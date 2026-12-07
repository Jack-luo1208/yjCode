function mergeVariablesWithPath(arg0, arg1) {
  closure_0 = arg1;
  const parts = arg0.split("/");
  const mapped = parts.map(() => { /* body not rendered: F9586 */ });
  const found = mapped.filter(Boolean);
  return found.join("/");
}
