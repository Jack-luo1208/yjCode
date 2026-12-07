function toJSON() {
  return { status: this.status, statusText: this.statusText, redirected: this.redirected, url: this.url };
}
