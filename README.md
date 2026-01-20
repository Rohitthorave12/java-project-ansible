# java-project-ansible
DevOps CI/CD Pipeline Project
This project demonstrates a comprehensive Continuous Integration/Continuous Deployment (CI/CD) pipeline for a Java-based application, orchestrating several industry-standard DevOps tools. The pipeline automates the entire process from source code commit to application deployment on multiple servers.
Architecture
The project leverages a decoupled architecture across multiple virtual machines to isolate responsibilities:
Jenkins Server: CI orchestration and Ansible control node.
SonarQube Server: Code quality analysis gateway.
Tomcat Servers (x2): Target application deployment environments (worker nodes).
(You can add a link to or embed your architecture diagram image here for better visualization.)
Technologies Used
Category	Tool	Description
Source Control	GitHub	Hosting the application source code.
Build	Maven	Java project build automation and dependency management.
Orchestration	Jenkins	Automation server managing the entire pipeline flow.
Configuration Mgt.	Ansible	Automating server setup and application deployment tasks.
Code Quality	SonarQube	Static code analysis and quality gate checks.
Artifact Storage	Amazon S3	Scalable and durable storage for build artifacts (.war files).
Application Server	Apache Tomcat	Web servers hosting the deployed Java application.
CI/CD Pipeline Workflow
The workflow is divided into two main phases, Continuous Integration (CI) and Continuous Deployment (CD).
1. Continuous Integration (CI) Phase
Source Code Management: Developers push code changes to the GitHub repository.
Build Trigger: Jenkins detects the commit and initiates the pipeline build.
Compilation & Testing: Maven builds the Java application, runs unit tests, and packages it into a .war artifact.
Code Quality Check: The code is sent to SonarQube for analysis and review.
Artifact Archiving: The successfully built .war file is uploaded to an Amazon S3 bucket.
2. Continuous Deployment (CD) Phase
Deployment Trigger: Upon successful completion of the CI phase, Jenkins triggers the CD stage.
Orchestrated Deployment: Jenkins executes an Ansible playbook via SSH on the control node.
Artifact Retrieval: The Ansible playbook pulls the latest .war file from S3.
Deployment to Servers: The artifact is deployed to the webapps directory of the two target Tomcat servers.
Application Live: The application is automatically unpacked and becomes accessible to end-users.
Project Scripts and Configuration Files
This project utilizes the following scripts and configuration files to automate the infrastructure setup and pipeline execution:
File Name	Type	Purpose
Pipeline.groovy	Groovy	The Jenkins Pipeline script that defines the stages and logic of the entire CI/CD workflow (build, test, deploy).
deploywithtomcat.yaml	YAML	An Ansible playbook likely used for the Continuous Deployment phase—fetching the artifact from S3 and deploying it to the Tomcat servers.
tomcat1.yaml	YAML	Another Ansible playbook likely used for initial setup, specifically installing and configuring the Tomcat service on the worker nodes.
ansible.sh	Shell Script	A script to automate the installation and configuration of Ansible on the control node VM.
jenkins.sh	Shell Script	A script to automate the installation and initial setup of Jenkins on its dedicated VM.
sonarqube.sh	Shell Script	A script to automate the installation and configuration of SonarQube on its dedicated VM.
Setup and Installation
Prerequisites
Four virtual machines (VMs) with network connectivity.
Running the Pipeline
Run Setup Scripts: Execute the shell scripts (ansible.sh, jenkins.sh, sonarqube.sh) on their respective VMs to get the base services running.
Configure Ansible: Ensure Ansible on the control node is configured with SSH keys for passwordless access to the Tomcat VMs.
Clone the repository:
bash
git clone https://github.com
Use code with caution.

Configure Jenkins Job:
Create a Jenkins Pipeline job.
Point the job configuration to use the Pipeline.groovy script within this repository.
Execute Playbooks Manually (Initial Setup): Run tomcat1.yaml manually via Ansible once to ensure Tomcat is installed on the worker nodes before the first pipeline run.
bash
ansible-playbook tomcat1.yaml
Use code with caution.

Trigger Build: Manually start the Jenkins job or push a new commit to GitHub to run the full CI/CD process defined in Pipeline.groovy.
