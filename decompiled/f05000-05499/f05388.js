function removePort(arg0) {
  return arg0.replace(/(?=([a-zA-Z0-9+.-]+:\/\/)?[^/]):\d+/, "");
}
