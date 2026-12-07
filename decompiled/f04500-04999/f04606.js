function f4606() {
  const metadata = this[closure_1_1].metadata;
  let statusText;
  if (metadata != null) {
    statusText = metadata.statusText;
  }
  if (statusText > null) {
    statusText = super_.statusText;
  }
  return statusText;
}
