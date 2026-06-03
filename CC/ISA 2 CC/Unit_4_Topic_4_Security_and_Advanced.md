# Unit 4: Cloud Security & Advanced Concepts - Exam Reference

## 1. Cloud Security Fundamentals
*   **Objectives:** Confidentiality, Integrity, Availability (CIA Triad), plus Cost-effectiveness, Reliability, and Performance.
*   **Infrastructure Types:** Security must be applied to both **Physical Infrastructure** (data centers) and **Virtual Infrastructure** (VMs, hypervisors).
*   **Physical Security:** Protection against intruders, natural disasters (floods), and human error. Requires a multi-layered approach (CCTV, man traps, backup systems, trained staff). *Rule:* Security is only as strong as its weakest link.
*   **Virtual Security Best Practices:**
    *   **Time Synchronization (NTP):** Crucial for log analysis and correlating events across distributed systems.
    *   **Identity Management (IMS):** Needs to scale. Often uses Federated Identity for Single Sign-On (SSO) across systems.
    *   **Access Management:** Multi-factor authentication for admins. No shared admin accounts. Whitelisting IP addresses.
    *   **Break-Glass Procedures:** Bypassing normal security controls in emergencies (must trigger alarms).
    *   **Key Management:** Secure generation, archiving, and revocation of encryption keys.
    *   **Security Testing:** Must test before deployment *and* continuously monitor for vulnerabilities (IDS/IPS).

## 2. Risk Management
The process of evaluating risks, deciding how to control them, and monitoring their operation.
*   **NIST Security Controls:** Divided into Technical, Operational, and Management categories.
*   **FIPS 200 Security Requirements:**
    *   *Low-Impact:* Limited degradation, primary functions still work.
    *   *Moderate-Impact:* Significant degradation, primary functions still work.
    *   *High-Impact:* Incapable of performing primary functions. (Needs greatest security controls).
*   **Risk Management Process:**
    1.  Categorize Information (Criticality & Sensitivity).
    2.  Select Security Controls.
    3.  Assess Risk (Do controls provide adequate protection?).
    4.  Implement Controls.
    5.  Operational Monitoring.
    6.  Periodic Review (for new threats/software).

## 3. Security Design Patterns
Standardized solutions to common security problems.
*   **Defense in Depth:** Layered defenses (e.g., VPN + Whitelisted IP + MFA).
*   **Honeypots:** Decoy systems to attract and trap attackers. Deployed by providers or customers.
*   **Sandboxes:** Executing software in a restricted environment to limit potential damage.
*   **Network Patterns:**
    *   *VM Isolation:* Encrypting traffic between VMs on the same hardware.
    *   *Subnet Isolation:* Physically separating admin, customer, and storage networks.
*   **Common Management Database (CMDB):** A central inventory of IT components and their configurations to simplify security management.

## 4. Cloud Threats: DoS & EDoS
*   **DoS (Denial of Service):** Overwhelming a target to render it unavailable to legitimate users. Targets capacity (Buffer Overflow or Flood attacks).
*   **DDoS (Distributed DoS):** Uses a network of compromised devices (**Botnet** made of zombies/bots) to launch the attack. Hard to block because the IP addresses belong to legitimate devices.
*   **EDoS (Economic Denial of Sustainability):** An attack specific to the cloud. Instead of crashing the server, it triggers the cloud's *auto-scaling* feature. The attacker generates fake traffic over a long period, causing the victim to consume massive resources and receive a huge bill, making the service economically unsustainable.

## 5. Edge and Fog Computing
*   **Problem with Cloud:** High latency, massive bandwidth costs for IoT, privacy concerns.
*   **Edge Computing:** Places storage and compute resources *closer* to where data is produced (devices, gateways, micro-data centers).
    *   *Benefits:* Ultra-low latency (single-digit ms), Bandwidth optimization (filter/compress data before sending to cloud), Enhanced Privacy (local processing keeps sensitive data off the public internet), Resilience (works offline).
*   **Heterogeneity Problem:** Edge devices range from tiny sensors to powerful gateways. *Solution:* "Computing Stream" - breaking apps into blocks and scheduling them dynamically across devices based on capacity/battery.
*   **Definitions:**
    *   *Cloudlet:* Mobile micro-cloud (data center in a box) at the edge.
    *   *Micro Data Center:* Small, self-contained modular unit.
    *   *Fog Computing:* Hierarchical resource pooling between the edge and the cloud.
*   **Frameworks:** OpenStack, Azure IoT Edge, AWS Greengrass.

## 6. Mnemonics & Memory Aids
**Risk Categories (TOM):**
*   **T**echnical
*   **O**perational
*   **M**anagement

**DoS vs. EDoS:**
*   **D**oS = **D**own the server (Short, massive spike).
*   **E**DoS = **E**mpty the wallet (Long, slow burn to trigger auto-scaling bills).

## 7. GATE Focus Point: EDoS Mechanics
*   **Question Type:** Differentiating between traditional attacks and cloud-native attacks.
*   **Key Fact:** DDoS aims to exhaust *technical* resources (CPU/Bandwidth) causing an outage. EDoS aims to exhaust *financial* resources by exploiting the cloud's elasticity (auto-scaling), meaning the service stays up, but the owner goes bankrupt.
