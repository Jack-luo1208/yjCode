function fromDeepLink(arg0) {
  const uRL = new URL(arg0);
  const url = uRL;
  let str = "";
  let str2 = "";
  if (uRL.host) {
    str2 = `${url.host}`;
  }
  let sum = str2;
  if (url.pathname) {
    sum = str2 + url.pathname;
  }
  if (url.search) {
    const searchParams = uRL.searchParams;
    const items = [];
    HermesBuiltin.applyArguments(searchParams.entries(), 0);
    const mapped = items.map(() => { /* body not rendered: F9650 */ });
    str = mapped.join("&");
  }
  let text = sum;
  if (str) {
    text = `${tmp3}?${str}`;
  }
  return text;
}
