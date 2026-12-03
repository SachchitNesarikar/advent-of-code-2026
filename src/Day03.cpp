#include <bits/stdc++.h>
using namespace std;

#define ll long long
#define ld long double

#include <bits/stdc++.h>
using namespace std;

#define ll long long
#define ld long double

void solve() {
    vector<string> s;
    string x;
    while (cin >> x) s.push_back(x);

    ll n = s.size(), m = s[0].size();
    ll res1 = 0, res2 = 0;
    for (ll r = 0; r < n; r++) {
        for (ll c1 = 0; c1 < m; c1++) {
            if (s[r][c1] != '#') continue;

            for (ll c2 = c1 + 1; c2 < m; c2++) {
                if (s[r][c2] != '#') continue;

                ll d = c2 - c1;
                if (r + d >= n) continue;

                if (s[r + d][c1] == '#' &&
                    s[r + d][c2] == '#') {
                    res1++;
                }
            }
        }
    }

    vector<pair<ll, ll>> T;

    for (ll i = 0; i < n; i++) {
        for (ll j = 0; j < m; j++) {
            if (s[i][j] == '#') {
                T.push_back({i, j});
            }
        }
    }

    for (ll i = 0; i < (ll)T.size(); i++) {
        auto [x1, y1] = T[i];

        for (ll j = i + 1; j < (ll)T.size(); j++) {
            auto [x2, y2] = T[j];

            ll dx = x2 - x1, dy = y2 - y1;

            for (auto& sign : {-1, 1}) {
                ll x3 = x1 - sign * dy;
                ll y3 = y1 + sign * dx;

                ll x4 = x2 - sign * dy;
                ll y4 = y2 + sign * dx;

                if (x3 < 0 || x3 >= n || y3 < 0 || y3 >= m ||
                    x4 < 0 || x4 >= n || y4 < 0 || y4 >= m)
                    continue;

                if (s[x3][y3] == '#' && s[x4][y4] == '#') {
                    res2++;
                }
            }
        }
    }

    res2 /= 4;

    cout << res1 << " " << res2 << '\n';
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t = 1;
    //cin >> t;
    while (t--) solve();
}