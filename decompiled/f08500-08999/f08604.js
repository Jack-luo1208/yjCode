function value(arg0) {
  const url = { hash: this.hash, host: this.host, hostname: this.hostname, href: this.href, origin: this.origin, pathname: this.pathname, port: this.port, protocol: this.protocol, search: this.search };
  return "" + this.constructor.name + " " + arg0(url);
}
