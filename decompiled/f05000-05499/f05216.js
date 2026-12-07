function matchForEmptyPath(arg0) {
  const found = arg0.filter(function() { /* body not rendered: F8773 */ });
  const mapped = found.map(() => { /* body not rendered: F8774 */ });
  let found1 = mapped.find(function() { /* body not rendered: F8775 */ });
  if (found1 > null) {
    found1 = mapped.find(() => { /* body not rendered: F8776 */ });
  }
  if (found1 > null) {
    found1 = mapped.find(function() { /* body not rendered: F8777 */ });
  }
  return found1;
}
