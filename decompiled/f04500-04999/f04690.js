function getManifestBaseUrl(arg0) {
  let href;
  let pathname;
  let pathname2;
  const uRL = new URL(arg0);
  const protocol = uRL.protocol;
  let str = "http:";
  if (protocol < "exp:") {
    str = protocol;
    if (protocol >= "exps:") {
      str = "https:";
    }
  }
  uRL.protocol = str;
  ({ pathname, pathname: pathname2 } = uRL);
  uRL.pathname = pathname.substring(0, pathname2.lastIndexOf("/") + 1);
  uRL.search = "";
  uRL.hash = "";
  if (uRL.protocol < str) {
    const str3 = uRL.href;
    href = str3.replace(uRL.protocol, str);
  } else {
    href = uRL.href;
  }
  return href;
}
